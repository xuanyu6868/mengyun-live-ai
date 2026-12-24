<template>
  <view class="studio">
    <web-view v-if="source" :src="source" />
    <view v-else class="notice">
      <text>尚未配置点蓝本地服务地址</text>
      <button @click="back">返回</button>
    </view>
  </view>
</template>

<script>
// 在构建时使用原工程的可信服务配置。页面参数不能指定服务器或携带令牌。
const ORIGIN = ''
const PAGES = [
  'live', 'setup', 'rooms', 'floating', 'voice', 'clone', 'scripts',
  'write', 'product', 'rules', 'account', 'server', 'guide', 'login'
]

export default {
  data() {
    return { source: '' }
  },
  onLoad(query) {
    const base = ORIGIN.replace(/\/$/, '')
    if (!/^https?:\/\/[a-z0-9.-]+(?::\d{1,5})?$/i.test(base)) return
    const page = PAGES.includes(query.page) ? query.page : 'setup'
    this.source = base + '/studio#' + page
  },
  methods: {
    back() {
      uni.navigateBack()
    }
  }
}
</script>

<style scoped>
.studio { min-height: 100vh; background: #090c13; color: #f4f7ff; }
.notice { padding: 30vh 36rpx 0; text-align: center; }
.notice button { margin-top: 32rpx; background: #4ef2d2; color: #031915; }
</style>
