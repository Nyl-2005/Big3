<script setup>
/**
 * CSDN风格底部组件
 * 包含版权信息、友情链接等
 */
</script>

<template>
  <footer class="csdn-footer">
    <div class="footer-container">
      <div class="footer-content">
        <div class="footer-section">
          <h4 class="footer-title">关于我们</h4>
          <ul class="footer-links">
            <li><a href="#">关于我们</a></li>
            <li><a href="#">联系我们</a></li>
            <li><a href="#">招贤纳士</a></li>
            <li><a href="#">广告服务</a></li>
          </ul>
        </div>
        
        <div class="footer-section">
          <h4 class="footer-title">帮助中心</h4>
          <ul class="footer-links">
            <li><a href="#">帮助中心</a></li>
            <li><a href="#">意见反馈</a></li>
            <li><a href="#">投诉举报</a></li>
            <li><a href="#">社区规则</a></li>
          </ul>
        </div>
        
        <div class="footer-section">
          <h4 class="footer-title">社区平台</h4>
          <ul class="footer-links">
            <li><a href="#">社区平台</a></li>
            <li><a href="#">内容商城</a></li>
            <li><a href="#">活动中心</a></li>
            <li><a href="#">专题活动</a></li>
          </ul>
        </div>
        
        <div class="footer-section">
          <h4 class="footer-title">关注我们</h4>
          <div class="follow-us">
            <div class="qrcode-box">
              <div class="qrcode-placeholder">
                <svg viewBox="0 0 24 24" width="48" height="48" fill="#c9cdd4">
                  <rect x="3" y="3" width="7" height="7" rx="1"/>
                  <rect x="14" y="3" width="7" height="7" rx="1"/>
                  <rect x="14" y="14" width="7" height="7" rx="1"/>
                  <rect x="3" y="14" width="7" height="7" rx="1"/>
                </svg>
              </div>
              <span>微信公众号</span>
            </div>
          </div>
        </div>
      </div>
      
      <div class="footer-bottom">
        <div class="copyright">
          © 2024 C博客. All Rights Reserved. 
        </div>
        <div class="footer-bottom-links">
          <a href="#">隐私政策</a>
          <span class="separator">|</span>
          <a href="#">用户协议</a>
          <span class="separator">|</span>
          <a href="#">服务条款</a>
          <span class="separator">|</span>
          <a href="#">网站地图</a>
        </div>
      </div>
    </div>
  </footer>
</template>

<style scoped>
/* CSDN风格底部 */
.csdn-footer {
  width: 100%;
  background: #2c3e50;
  margin-top: 60px;
}

.footer-container {
  width: 1400px;
  margin: 0 auto;
  padding: 48px 0 24px;
}

.footer-content {
  display: flex;
  justify-content: space-between;
  padding-bottom: 32px;
  border-bottom: 1px solid #3d5065;
}

.footer-section {
  flex: 1;
}

.footer-title {
  font-size: 15px;
  font-weight: 600;
  color: #fff;
  margin: 0 0 20px;
}

.footer-links {
  list-style: none;
  margin: 0;
  padding: 0;
}

.footer-links li {
  margin-bottom: 12px;
}

.footer-links a {
  font-size: 14px;
  color: #a9b2bc;
  text-decoration: none;
  transition: color 0.2s;
}

.footer-links a:hover {
  color: #fff;
}

.follow-us {
  display: flex;
}

.qrcode-box {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
}

.qrcode-placeholder {
  width: 88px;
  height: 88px;
  background: #3d5065;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.qrcode-box span {
  font-size: 12px;
  color: #a9b2bc;
}

.footer-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 24px;
}

.copyright {
  font-size: 13px;
  color: #86909c;
}

.footer-bottom-links {
  display: flex;
  align-items: center;
  gap: 12px;
}

.footer-bottom-links a {
  font-size: 13px;
  color: #86909c;
  text-decoration: none;
  transition: color 0.2s;
}

.footer-bottom-links a:hover {
  color: #fff;
}

.separator {
  color: #3d5065;
}
</style>
