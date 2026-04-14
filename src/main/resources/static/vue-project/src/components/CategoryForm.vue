<template>
  <div>
    <h2>Category Form</h2>

    <input v-model="form.name" placeholder="Tên" />

    <button @click="save">Lưu</button>

    <hr />
    <router-link to="/category">Quay lại</router-link>
  </div>
</template>

<script>
import api from "../api/categoryApi";

export default {
  data() {
    return {
      form: { id: "", name: "" }
    };
  },

  methods: {
    load() {
      const id = this.$route.params.id;

      if (id != 0) {
        api.getById(id).then(res => {
          this.form = res.data;
        });
      }
    },

    save() {
      if (!this.form.id) {
        api.create({ name: this.form.name })
          .then(() => this.$router.push("/category"));
      } else {
        api.update(this.form.id, this.form)
          .then(() => this.$router.push("/category"));
      }
    }
  },

  mounted() {
    this.load();
  }
};
</script>