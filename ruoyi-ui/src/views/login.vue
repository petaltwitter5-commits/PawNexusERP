<template>
  <div class="login">
    <div class="login-decoration login-decoration--amber"></div>
    <div class="login-decoration login-decoration--green"></div>

    <div class="login-shell">
      <section class="brand-panel">
        <div class="brand-mark">
          <img :src="brandLogo" alt="PawNexus" class="brand-logo">
          <div>
            <span class="brand-kicker">PawNexus Pet Distributor Suite</span>
            <h1>{{ title }}</h1>
          </div>
        </div>

        <p class="brand-copy">
          面向宠物经销商的客户、商品、订单、库存一体化后台。把渠道订货、销售审批、仓库发货和经营数据放到同一个工作台里。
        </p>

        <div class="brand-tags">
          <span>客户协同</span>
          <span>SKU 经营</span>
          <span>销售审批</span>
          <span>仓配履约</span>
        </div>

        <div class="brand-grid">
          <article v-for="signal in brandSignals" :key="signal.title" class="brand-card">
            <span class="brand-card__eyebrow">{{ signal.title }}</span>
            <strong>{{ signal.value }}</strong>
            <p>{{ signal.desc }}</p>
          </article>
        </div>

        <div class="brand-footnote">
          <span>当前联调账号</span>
          <strong>admin / admin123</strong>
        </div>
      </section>

      <section class="form-panel">
        <div class="form-panel__header">
          <span class="form-panel__eyebrow">业务登录</span>
          <h3>进入宠物经销商后台</h3>
          <p>从销售单提审到仓库履约，我们在一个系统里协同。</p>
        </div>

        <el-form ref="loginForm" :model="loginForm" :rules="loginRules" class="login-form">
          <el-form-item prop="username">
            <el-input
              v-model="loginForm.username"
              type="text"
              auto-complete="off"
              placeholder="请输入账号"
            >
              <svg-icon slot="prefix" icon-class="user" class="el-input__icon input-icon" />
            </el-input>
          </el-form-item>

          <el-form-item prop="password">
            <el-input
              v-model="loginForm.password"
              type="password"
              auto-complete="off"
              placeholder="请输入密码"
              @keyup.enter.native="handleLogin"
            >
              <svg-icon slot="prefix" icon-class="password" class="el-input__icon input-icon" />
            </el-input>
          </el-form-item>

          <el-form-item prop="code" v-if="captchaEnabled">
            <div class="captcha-row">
              <el-input
                v-model="loginForm.code"
                auto-complete="off"
                placeholder="请输入验证码"
                @keyup.enter.native="handleLogin"
              >
                <svg-icon slot="prefix" icon-class="validCode" class="el-input__icon input-icon" />
              </el-input>
              <div class="login-code">
                <img :src="codeUrl" @click="getCode" class="login-code-img">
              </div>
            </div>
          </el-form-item>

          <div class="form-panel__options">
            <el-checkbox v-model="loginForm.rememberMe">记住密码</el-checkbox>
            <router-link v-if="register" class="link-type" :to="'/register'">立即注册</router-link>
          </div>

          <el-form-item>
            <el-button
              :loading="loading"
              size="medium"
              type="primary"
              class="login-submit"
              @click.native.prevent="handleLogin"
            >
              <span v-if="!loading">登 录</span>
              <span v-else>登 录 中...</span>
            </el-button>
          </el-form-item>
        </el-form>
      </section>
    </div>

    <div class="page-footer">
      <span>{{ footerContent }}</span>
    </div>
  </div>
</template>

<script>
import Cookies from "js-cookie"
import { encrypt, decrypt } from "@/utils/jsencrypt"
import defaultSettings from "@/settings"
import brandLogo from "@/assets/logo/paw-nexus-logo.svg"

export default {
  name: "Login",
  data() {
    return {
      title: process.env.VUE_APP_TITLE,
      footerContent: defaultSettings.footerContent,
      brandLogo,
      codeUrl: "",
      brandSignals: [
        {
          title: "渠道经营",
          value: "客户 / 门店 / 经销商",
          desc: "维护分销客户、联系人和信用额度，支持多类型渠道协同。"
        },
        {
          title: "订单推进",
          value: "提审 / 审批 / 履约",
          desc: "围绕销售订单完成业务提审、审核通过和后续发货节奏。"
        },
        {
          title: "商品经营",
          value: "主粮 / 零食 / 用品",
          desc: "统一管理宠物食品与用品 SKU，支撑经销价格和库存流转。"
        }
      ],
      loginForm: {
        username: "admin",
        password: "admin123",
        rememberMe: false,
        code: "",
        uuid: ""
      },
      loginRules: {
        username: [
          { required: true, trigger: "blur", message: "请输入您的账号" }
        ],
        password: [
          { required: true, trigger: "blur", message: "请输入您的密码" }
        ],
        code: []
      },
      loading: false,
      captchaEnabled: false,
      register: false,
      redirect: undefined
    }
  },
  watch: {
    $route: {
      handler(route) {
        this.redirect = route.query && route.query.redirect
      },
      immediate: true
    }
  },
  created() {
    this.getCookie()
  },
  methods: {
    getCookie() {
      const username = Cookies.get("username")
      const password = Cookies.get("password")
      const rememberMe = Cookies.get("rememberMe")
      this.loginForm = {
        ...this.loginForm,
        username: username === undefined ? this.loginForm.username : username,
        password: password === undefined ? this.loginForm.password : decrypt(password),
        rememberMe: rememberMe === undefined ? false : Boolean(rememberMe)
      }
    },
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.loading = true
          if (this.loginForm.rememberMe) {
            Cookies.set("username", this.loginForm.username, { expires: 30 })
            Cookies.set("password", encrypt(this.loginForm.password), { expires: 30 })
            Cookies.set("rememberMe", this.loginForm.rememberMe, { expires: 30 })
          } else {
            Cookies.remove("username")
            Cookies.remove("password")
            Cookies.remove("rememberMe")
          }
          this.$store.dispatch("Login", this.loginForm).then(() => {
            this.$router.push({ path: this.redirect || "/" }).catch(() => {})
          }).catch(() => {
            this.loading = false
          })
        }
      })
    }
  }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.login {
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 100%;
  overflow: hidden;
  padding: 36px 24px 72px;
  background:
    radial-gradient(circle at top left, rgba(244, 178, 94, 0.26), transparent 34%),
    radial-gradient(circle at bottom right, rgba(47, 125, 98, 0.22), transparent 32%),
    linear-gradient(135deg, #f7f1e6, #efe5d2);
}

.login-decoration {
  position: absolute;
  border-radius: 999px;
  filter: blur(10px);
  opacity: 0.9;
}

.login-decoration--amber {
  top: 8%;
  left: -80px;
  width: 240px;
  height: 240px;
  background: rgba(244, 178, 94, 0.2);
}

.login-decoration--green {
  right: -90px;
  bottom: 10%;
  width: 280px;
  height: 280px;
  background: rgba(47, 125, 98, 0.16);
}

.login-shell {
  position: relative;
  z-index: 1;
  display: grid;
  grid-template-columns: minmax(0, 1.2fr) minmax(360px, 440px);
  width: min(1180px, 100%);
  overflow: hidden;
  border-radius: 30px;
  background: rgba(255, 252, 247, 0.82);
  box-shadow: 0 34px 70px rgba(56, 71, 60, 0.16);
  backdrop-filter: blur(14px);
}

.brand-panel {
  padding: 42px 42px 36px;
  background:
    radial-gradient(circle at top right, rgba(244, 178, 94, 0.24), transparent 32%),
    linear-gradient(145deg, #173c33, #2f7d62 72%);
  color: #fffaf2;
}

.brand-mark {
  display: flex;
  align-items: center;
  gap: 18px;
}

.brand-logo {
  width: 68px;
  height: 68px;
  flex-shrink: 0;
}

.brand-kicker {
  display: inline-block;
  margin-bottom: 8px;
  font-size: 12px;
  font-weight: 700;
  letter-spacing: 0.1em;
  text-transform: uppercase;
  color: rgba(255, 250, 242, 0.72);
}

.brand-panel h1 {
  margin: 0;
  font-size: 34px;
  line-height: 1.15;
  color: #fffaf2;
}

.brand-copy {
  margin: 24px 0 0;
  max-width: 560px;
  font-size: 15px;
  line-height: 1.9;
  color: rgba(255, 250, 242, 0.82);
}

.brand-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-top: 22px;
}

.brand-tags span {
  padding: 7px 12px;
  border-radius: 999px;
  background: rgba(255, 255, 255, 0.12);
  border: 1px solid rgba(255, 255, 255, 0.14);
  font-size: 12px;
  font-weight: 700;
  color: #fff7ee;
}

.brand-grid {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 14px;
  margin-top: 30px;
}

.brand-card {
  padding: 18px 16px;
  border-radius: 22px;
  background: rgba(255, 255, 255, 0.1);
  border: 1px solid rgba(255, 255, 255, 0.12);
}

.brand-card__eyebrow {
  display: block;
  font-size: 12px;
  color: rgba(255, 250, 242, 0.72);
}

.brand-card strong {
  display: block;
  margin: 10px 0 8px;
  font-size: 18px;
  line-height: 1.3;
  color: #fffefb;
}

.brand-card p {
  margin: 0;
  font-size: 12px;
  line-height: 1.7;
  color: rgba(255, 250, 242, 0.76);
}

.brand-footnote {
  display: inline-flex;
  flex-direction: column;
  gap: 6px;
  margin-top: 24px;
  padding: 14px 16px;
  border-radius: 18px;
  background: rgba(255, 248, 237, 0.12);
  border: 1px solid rgba(255, 255, 255, 0.12);
}

.brand-footnote span {
  font-size: 12px;
  color: rgba(255, 250, 242, 0.7);
}

.brand-footnote strong {
  font-size: 16px;
  color: #fffefb;
}

.form-panel {
  display: flex;
  flex-direction: column;
  justify-content: center;
  padding: 42px 40px 36px;
}

.form-panel__header {
  margin-bottom: 26px;
}

.form-panel__eyebrow {
  display: inline-flex;
  align-items: center;
  padding: 6px 10px;
  border-radius: 999px;
  background: rgba(47, 125, 98, 0.1);
  color: #275d4d;
  font-size: 12px;
  font-weight: 700;
}

.form-panel__header h3 {
  margin: 16px 0 10px;
  font-size: 28px;
  line-height: 1.2;
  color: #21312d;
}

.form-panel__header p {
  margin: 0;
  font-size: 14px;
  line-height: 1.8;
  color: #6f7a75;
}

.login-form {
  width: 100%;
}

.input-icon {
  width: 14px;
  height: 39px;
  margin-left: 2px;
}

.captcha-row {
  display: grid;
  grid-template-columns: minmax(0, 1fr) 112px;
  gap: 12px;
  align-items: center;
}

.login-code {
  width: 100%;
  height: 44px;
  overflow: hidden;
  border-radius: 14px;

  img {
    width: 100%;
    height: 100%;
    cursor: pointer;
    vertical-align: middle;
  }
}

.form-panel__options {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  margin: 4px 0 24px;
  font-size: 13px;
}

.link-type {
  color: #2f7d62;
}

.login-submit {
  width: 100%;
  height: 46px;
  border-radius: 14px;
  font-size: 15px;
  font-weight: 700;
  border: none;
  background: linear-gradient(135deg, #2f7d62, #4f9d81);
  box-shadow: 0 12px 24px rgba(47, 125, 98, 0.2);
}

.page-footer {
  position: fixed;
  left: 0;
  right: 0;
  bottom: 0;
  z-index: 1;
  padding: 14px 20px 16px;
  text-align: center;
  color: #6f7773;
  font-size: 12px;
  letter-spacing: 0.04em;
}

::v-deep .login-form .el-input__inner {
  height: 46px;
  border-radius: 14px;
  border-color: rgba(205, 193, 173, 0.88);
  background: rgba(255, 252, 247, 0.92);
}

::v-deep .login-form .el-input__inner:focus {
  border-color: rgba(47, 125, 98, 0.48);
  box-shadow: 0 0 0 3px rgba(47, 125, 98, 0.08);
}

::v-deep .login-form .el-checkbox__label {
  color: #6c7672;
}

.login-code-img {
  height: 44px;
}

@media (max-width: 1080px) {
  .login-shell {
    grid-template-columns: 1fr;
    max-width: 760px;
  }

  .brand-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .login {
    padding: 20px 14px 76px;
  }

  .brand-panel,
  .form-panel {
    padding: 28px 22px;
  }

  .brand-mark {
    align-items: flex-start;
    flex-direction: column;
  }

  .brand-panel h1 {
    font-size: 28px;
  }

  .form-panel__header h3 {
    font-size: 24px;
  }

  .captcha-row {
    grid-template-columns: 1fr;
  }
}
</style>
