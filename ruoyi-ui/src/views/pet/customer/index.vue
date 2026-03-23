<template>
  <div class="pet-page">
    <pet-base-customer />
  </div>
</template>

<script>
import PetBaseCustomer from "@/views/pet/base/customer/index"

export default {
  name: "PetCustomerAlias",
  components: {
    PetBaseCustomer
  }
}
</script>
