<template>
  <div class="app-container pet-page org-entry">
    <el-card shadow="never" class="org-entry__head">
      <div slot="header">
        <span>组织架构</span>
      </div>
      <p>用于维护部门、岗位、职员信息，支撑权限分配与业务归属。</p>
    </el-card>

    <el-row :gutter="16">
      <el-col :xs="24" :sm="12" :md="8">
        <div class="entry-card" @click="go('/system/dept')">
          <i class="el-icon-office-building"></i>
          <strong>部门管理</strong>
          <span>维护部门树与上下级关系</span>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :md="8">
        <div class="entry-card" @click="go('/system/post')">
          <i class="el-icon-s-management"></i>
          <strong>岗位管理</strong>
          <span>维护岗位编码、名称与排序</span>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :md="8">
        <div class="entry-card" @click="go('/system/user')">
          <i class="el-icon-user-solid"></i>
          <strong>职员管理</strong>
          <span>维护用户档案、角色与归属部门</span>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script>
export default {
  name: "PetBaseOrg",
  methods: {
    go(path) {
      this.$router.push(path).catch(() => {})
    }
  }
}
</script>

<style scoped>
.org-entry__head {
  margin-bottom: 16px;
}

.org-entry__head p {
  margin: 0;
  color: #5f6b65;
}

.entry-card {
  height: 138px;
  border: 1px solid #dfe8e3;
  border-radius: 12px;
  background: #fcfffd;
  padding: 16px;
  cursor: pointer;
  display: flex;
  flex-direction: column;
  gap: 8px;
  transition: all 0.2s ease;
}

.entry-card:hover {
  border-color: #84b9a4;
  box-shadow: 0 8px 16px rgba(27, 77, 62, 0.08);
  transform: translateY(-2px);
}

.entry-card i {
  font-size: 22px;
  color: #2f7d62;
}

.entry-card strong {
  font-size: 17px;
  color: #203b31;
}

.entry-card span {
  font-size: 13px;
  color: #6b7771;
  line-height: 1.6;
}
</style>
