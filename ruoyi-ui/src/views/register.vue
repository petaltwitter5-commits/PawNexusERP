<template>
  <div class="register">
    <div class="register-decoration register-decoration--amber"></div>
    <div class="register-decoration register-decoration--green"></div>

    <div class="register-shell">
      <section class="register-brand">
        <div class="register-brand__mark">
          <img :src="brandLogo" alt="PawNexus" class="register-brand__logo">
          <div>
            <span class="register-brand__kicker">PawNexus Account Setup</span>
            <h1>{{ title }}</h1>
          </div>
        </div>

        <p class="register-brand__copy">
          为宠物经销商团队提供统一账号入口。客户协同、SKU 管理、销售审批和仓配履约都在同一后台完成。
        </p>

        <div class="register-brand__tags">
          <span>渠道伙伴</span>
          <span>业务人员</span>
          <span>审批协同</span>
          <span>经营后台</span>
        </div>

        <div class="register-brand__notes">
          <article v-for="item in registerNotes" :key="item.title" class="register-note">
            <span>{{ item.title }}</span>
            <strong>{{ item.value }}</strong>
            <p>{{ item.desc }}</p>
          </article>
        </div>
      </section>

      <section class="register-panel">
        <div class="register-panel__header">
          <span class="register-panel__eyebrow">账号注册</span>
          <h3>创建新的后台账户</h3>
          <p>用于接入客户协同、订单审批和库存业务流转。</p>
        </div>

        <el-form ref="registerForm" :model="registerForm" :rules="registerRules" class="register-form">
          <el-form-item prop="username">
            <el-input v-model="registerForm.username" type="text" auto-complete="off" placeholder="请输入账号">
              <svg-icon slot="prefix" icon-class="user" class="el-input__icon input-icon" />
            </el-input>
          </el-form-item>

          <el-form-item prop="password">
            <el-input
              v-model="registerForm.password"
              type="password"
              auto-complete="off"
              placeholder="请输入密码"
              @keyup.enter.native="handleRegister"
            >
              <svg-icon slot="prefix" icon-class="password" class="el-input__icon input-icon" />
            </el-input>
          </el-form-item>

          <el-form-item prop="confirmPassword">
            <el-input
              v-model="registerForm.confirmPassword"
              type="password"
              auto-complete="off"
              placeholder="请确认密码"
              @keyup.enter.native="handleRegister"
            >
              <svg-icon slot="prefix" icon-class="password" class="el-input__icon input-icon" />
            </el-input>
          </el-form-item>

          <el-form-item prop="code" v-if="captchaEnabled">
            <div class="captcha-row">
              <el-input
                v-model="registerForm.code"
                auto-complete="off"
                placeholder="请输入验证码"
                @keyup.enter.native="handleRegister"
              >
                <svg-icon slot="prefix" icon-class="validCode" class="el-input__icon input-icon" />
              </el-input>
              <div class="register-code">
                <img :src="codeUrl" @click="getCode" class="register-code-img">
              </div>
            </div>
          </el-form-item>

          <el-form-item>
            <el-button
              :loading="loading"
              size="medium"
              type="primary"
              class="register-submit"
              @click.native.prevent="handleRegister"
            >
              <span v-if="!loading">注 册</span>
              <span v-else>注 册 中...</span>
            </el-button>
          </el-form-item>

          <div class="register-panel__footer">
            <router-link class="link-type" :to="'/login'">使用已有账户登录</router-link>
          </div>
        </el-form>
      </section>
    </div>

    <div class="page-footer">
      <span>{{ footerContent }}</span>
    </div>
  </div>
</template>

<script>
import { getCodeImg, register } from "@/api/login"
import defaultSettings from "@/settings"
import brandLogo from "@/assets/logo/paw-nexus-logo.svg"

export default {
  name: "Register",
  data() {
    const equalToPassword = (rule, value, callback) => {
      if (this.registerForm.password !== value) {
        callback(new Error("两次输入的密码不一致"))
      } else {
        callback()
      }
    }

    return {
      title: process.env.VUE_APP_TITLE,
      footerContent: defaultSettings.footerContent,
      brandLogo,
      codeUrl: "",
      registerNotes: [
        {
          title: "适用团队",
          value: "业务 / 财务 / 仓配",
          desc: "面向宠物经销商各岗位协同使用。"
        },
        {
          title: "业务入口",
          value: "客户 / 商品 / 订单",
          desc: "注册后即可进入统一经营后台。"
        },
        {
          title: "安全校验",
          value: "密码 + 验证码",
          desc: "保证账号创建流程具备基础校验。"
        }
      ],
      registerForm: {
        username: "",
        password: "",
        confirmPassword: "",
        code: "",
        uuid: ""
      },
      registerRules: {
        username: [
          { required: true, trigger: "blur", message: "请输入您的账号" },
          { min: 2, max: 20, message: "用户账号长度必须介于 2 和 20 之间", trigger: "blur" }
        ],
        password: [
          { required: true, trigger: "blur", message: "请输入您的密码" },
          { min: 5, max: 20, message: "用户密码长度必须介于 5 和 20 之间", trigger: "blur" },
          { pattern: /^[^<>\"'|\\\\]+$/, message: "不能包含非法字符：< > \\\" ' \\\\ |", trigger: "blur" }
        ],
        confirmPassword: [
          { required: true, trigger: "blur", message: "请再次输入您的密码" },
          { required: true, validator: equalToPassword, trigger: "blur" }
        ],
        code: [{ required: true, trigger: "change", message: "请输入验证码" }]
      },
      loading: false,
      captchaEnabled: true
    }
  },
  created() {
    this.getCode()
  },
  methods: {
    getCode() {
      getCodeImg().then(res => {
        this.captchaEnabled = res.captchaEnabled === undefined ? true : res.captchaEnabled
        if (this.captchaEnabled) {
          this.codeUrl = "data:image/gif;base64," + res.img
          this.registerForm.uuid = res.uuid
        }
      })
    },
    handleRegister() {
      this.$refs.registerForm.validate(valid => {
        if (valid) {
          this.loading = true
          register(this.registerForm).then(() => {
            const username = this.registerForm.username
            this.$alert(`<font color='red'>恭喜你，您的账号 ${username} 注册成功！</font>`, "系统提示", {
              dangerouslyUseHTMLString: true,
              type: "success"
            }).then(() => {
              this.$router.push("/login")
            }).catch(() => {})
          }).catch(() => {
            this.loading = false
            if (this.captchaEnabled) {
              this.getCode()
            }
          })
        }
      })
    }
  }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.register {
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

.register-decoration {
  position: absolute;
  border-radius: 999px;
  filter: blur(10px);
  opacity: 0.9;
}

.register-decoration--amber {
  top: 8%;
  left: -80px;
  width: 240px;
  height: 240px;
  background: rgba(244, 178, 94, 0.2);
}

.register-decoration--green {
  right: -90px;
  bottom: 10%;
  width: 280px;
  height: 280px;
  background: rgba(47, 125, 98, 0.16);
}

.register-shell {
  position: relative;
  z-index: 1;
  display: grid;
  grid-template-columns: minmax(0, 1.15fr) minmax(360px, 440px);
  width: min(1180px, 100%);
  overflow: hidden;
  border-radius: 30px;
  background: rgba(255, 252, 247, 0.82);
  box-shadow: 0 34px 70px rgba(56, 71, 60, 0.16);
  backdrop-filter: blur(14px);
}

.register-brand {
  padding: 42px 42px 36px;
  background:
    radial-gradient(circle at top right, rgba(244, 178, 94, 0.24), transparent 32%),
    linear-gradient(145deg, #173c33, #2f7d62 72%);
  color: #fffaf2;
}

.register-brand__mark {
  display: flex;
  align-items: center;
  gap: 18px;
}

.register-brand__logo {
  width: 68px;
  height: 68px;
  flex-shrink: 0;
}

.register-brand__kicker {
  display: inline-block;
  margin-bottom: 8px;
  font-size: 12px;
  font-weight: 700;
  letter-spacing: 0.1em;
  text-transform: uppercase;
  color: rgba(255, 250, 242, 0.72);
}

.register-brand h1 {
  margin: 0;
  font-size: 34px;
  line-height: 1.15;
  color: #fffaf2;
}

.register-brand__copy {
  margin: 24px 0 0;
  max-width: 560px;
  font-size: 15px;
  line-height: 1.9;
  color: rgba(255, 250, 242, 0.82);
}

.register-brand__tags {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-top: 22px;
}

.register-brand__tags span {
  padding: 7px 12px;
  border-radius: 999px;
  background: rgba(255, 255, 255, 0.12);
  border: 1px solid rgba(255, 255, 255, 0.14);
  font-size: 12px;
  font-weight: 700;
  color: #fff7ee;
}

.register-brand__notes {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 14px;
  margin-top: 30px;
}

.register-note {
  padding: 18px 16px;
  border-radius: 22px;
  background: rgba(255, 255, 255, 0.1);
  border: 1px solid rgba(255, 255, 255, 0.12);
}

.register-note span {
  display: block;
  font-size: 12px;
  color: rgba(255, 250, 242, 0.72);
}

.register-note strong {
  display: block;
  margin: 10px 0 8px;
  font-size: 18px;
  line-height: 1.3;
  color: #fffefb;
}

.register-note p {
  margin: 0;
  font-size: 12px;
  line-height: 1.7;
  color: rgba(255, 250, 242, 0.76);
}

.register-panel {
  display: flex;
  flex-direction: column;
  justify-content: center;
  padding: 42px 40px 36px;
}

.register-panel__header {
  margin-bottom: 26px;
}

.register-panel__eyebrow {
  display: inline-flex;
  align-items: center;
  padding: 6px 10px;
  border-radius: 999px;
  background: rgba(47, 125, 98, 0.1);
  color: #275d4d;
  font-size: 12px;
  font-weight: 700;
}

.register-panel__header h3 {
  margin: 16px 0 10px;
  font-size: 28px;
  line-height: 1.2;
  color: #21312d;
}

.register-panel__header p {
  margin: 0;
  font-size: 14px;
  line-height: 1.8;
  color: #6f7a75;
}

.register-form {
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

.register-code {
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

.register-submit {
  width: 100%;
  height: 46px;
  border-radius: 14px;
  font-size: 15px;
  font-weight: 700;
  border: none;
  background: linear-gradient(135deg, #2f7d62, #4f9d81);
  box-shadow: 0 12px 24px rgba(47, 125, 98, 0.2);
}

.register-panel__footer {
  display: flex;
  justify-content: flex-end;
  margin-top: 8px;
  font-size: 13px;
}

.link-type {
  color: #2f7d62;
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

::v-deep .register-form .el-input__inner {
  height: 46px;
  border-radius: 14px;
  border-color: rgba(205, 193, 173, 0.88);
  background: rgba(255, 252, 247, 0.92);
}

::v-deep .register-form .el-input__inner:focus {
  border-color: rgba(47, 125, 98, 0.48);
  box-shadow: 0 0 0 3px rgba(47, 125, 98, 0.08);
}

.register-code-img {
  height: 44px;
}

@media (max-width: 1080px) {
  .register-shell {
    grid-template-columns: 1fr;
    max-width: 760px;
  }

  .register-brand__notes {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .register {
    padding: 20px 14px 76px;
  }

  .register-brand,
  .register-panel {
    padding: 28px 22px;
  }

  .register-brand__mark {
    align-items: flex-start;
    flex-direction: column;
  }

  .register-brand h1 {
    font-size: 28px;
  }

  .register-panel__header h3 {
    font-size: 24px;
  }

  .captcha-row {
    grid-template-columns: 1fr;
  }
}
</style>
