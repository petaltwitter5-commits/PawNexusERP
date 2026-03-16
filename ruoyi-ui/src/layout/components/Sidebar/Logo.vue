<template>
  <div class="sidebar-logo-container" :class="{'collapse':collapse}" :style="{ backgroundColor: sideTheme === 'theme-dark' && navType !== 3 ? variables.menuBackground : variables.menuLightBackground }">
    <transition name="sidebarLogoFade">
      <router-link v-if="collapse" key="collapse" class="sidebar-logo-link" to="/">
        <img v-if="logo" :src="logo" class="sidebar-logo" />
      </router-link>
      <router-link v-else key="expand" class="sidebar-logo-link" to="/">
        <img v-if="logo" :src="logo" class="sidebar-logo" />
        <div class="brand-copy">
          <h1 class="sidebar-title" :style="{ color: sideTheme === 'theme-dark' && navType !== 3 ? variables.logoTitleColor : variables.logoLightTitleColor }">{{ title }}</h1>
          <p class="sidebar-subtitle">宠物经销商ERP</p>
        </div>
      </router-link>
    </transition>
  </div>
</template>

<script>
import logoImg from '@/assets/logo/paw-nexus-logo.svg'
import variables from '@/assets/styles/variables.scss'

export default {
  name: 'SidebarLogo',
  props: {
    collapse: {
      type: Boolean,
      required: true
    }
  },
  computed: {
    variables() {
      return variables
    },
    sideTheme() {
      return this.$store.state.settings.sideTheme
    },
    navType() {
      return this.$store.state.settings.navType
    }
  },
  data() {
    return {
      title: 'PawNexus',
      logo: logoImg
    }
  }
}
</script>

<style lang="scss" scoped>
.sidebarLogoFade-enter-active {
  transition: opacity 1.5s;
}

.sidebarLogoFade-enter,
.sidebarLogoFade-leave-to {
  opacity: 0;
}

.sidebar-logo-container {
  position: relative;
  height: 64px;
  line-height: 64px;
  background: transparent;
  text-align: center;
  overflow: hidden;
  border-bottom: 1px solid rgba(255, 245, 234, 0.08);

  & .sidebar-logo-link {
    height: 100%;
    width: 100%;
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 12px;
    padding: 0 14px;

    & .sidebar-logo {
      width: 38px;
      height: 38px;
      flex-shrink: 0;
    }

    & .brand-copy {
      min-width: 0;
      text-align: left;
    }

    & .sidebar-title {
      display: block;
      margin: 0;
      color: #fff;
      font-weight: 700;
      line-height: 1.15;
      font-size: 16px;
      letter-spacing: 0.02em;
    }

    & .sidebar-subtitle {
      margin: 3px 0 0;
      font-size: 11px;
      line-height: 1.2;
      color: rgba(255, 245, 234, 0.68);
      letter-spacing: 0.08em;
      text-transform: uppercase;
    }
  }

  &.collapse {
    .sidebar-logo-link {
      padding: 0;
    }
  }
}
</style>
