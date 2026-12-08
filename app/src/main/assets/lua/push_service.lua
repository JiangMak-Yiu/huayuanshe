-- ============================================================
-- 华缘社 · 远程通知轮询脚本 (push_service.lua)
-- 版本: 1.0   引擎: luaj 3.0.1 (Lua 5.2 语法)
-- 用途: 定时拉取一个远端 JSON，发现 version 增长则本地弹通知
-- 说明: 设置页的「通道 / 端点 / Token / 间隔」会以 CFG_OVERRIDE
--       注入，覆盖下方默认值，因此改配置不需要改脚本。
-- ============================================================

local CFG = {
  provider = "weiyun_direct",   -- weiyun_direct | http_json | weiyun_api
  endpoint = "",                -- 微云分享直链 或 任意静态 JSON 地址
  token    = "",                -- weiyun_api 模式才需要
  interval = 900,               -- 秒，最小 900（15 分钟）
  channel  = "remote_notify",
}

-- 设置页注入的覆盖项
if type(CFG_OVERRIDE) == "table" then
  for k, v in pairs(CFG_OVERRIDE) do
    if v ~= nil and v ~= "" then CFG[k] = v end
  end
end

local KEY_VERSION = "notice_version"

-- 通道：微云分享直链
local function fetch_weiyun_direct()
  return hy.http_get(CFG.endpoint, {
    ["User-Agent"] = "Mozilla/5.0 (Linux; Android 13) HuayuanShe/1.0"
  })
end

-- 通道：任意静态 JSON（GitHub raw / Gitee raw / 自建）
local function fetch_http_json()
  return hy.http_get(CFG.endpoint, { ["Accept"] = "application/json" })
end

-- 通道：微云开放接口（需 token）
local function fetch_weiyun_api()
  return hy.http_get(CFG.endpoint, {
    ["Authorization"] = "Bearer " .. CFG.token,
    ["Accept"] = "application/json"
  })
end

local ROUTES = {
  weiyun_direct = fetch_weiyun_direct,
  http_json     = fetch_http_json,
  weiyun_api    = fetch_weiyun_api,
}

local function parse(body)
  local ok, data = pcall(hy.json_decode, body)
  if not ok or type(data) ~= "table" then return nil, "JSON 解析失败" end
  if type(data.version) ~= "number" then return nil, "缺少 version 字段" end
  return data
end

function onLoad()
  hy.log("push_service 已加载, provider=" .. tostring(CFG.provider))
end

function onTick()
  if CFG.endpoint == nil or CFG.endpoint == "" then
    hy.log("未配置端点，请在设置页填写通道地址")
    return
  end

  local fetch = ROUTES[CFG.provider]
  if not fetch then hy.log("未知 provider: " .. tostring(CFG.provider)); return end

  local body, code = fetch()
  if code ~= 200 or not body or body == "" then
    hy.log("请求失败 code=" .. tostring(code)); return
  end

  local data, err = parse(body)
  if not data then hy.log(err); return end

  local last = hy.kv_get(KEY_VERSION, 0)
  if data.version <= last then
    hy.log("无新通知 (远端 " .. data.version .. " / 本地 " .. last .. ")")
    return
  end

  local ok_notify = hy.notify(
    data.title or "华缘社",
    data.content or "有新内容",
    1001
  )
  hy.kv_set(KEY_VERSION, data.version)
  hy.log("已推送 version=" .. tostring(data.version) .. " notify=" .. tostring(ok_notify))
end
