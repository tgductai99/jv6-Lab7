// src/api/userApi.js
import axios from "axios";

const URL = "http://localhost:8080/api/users";

export default {
  getAll: () => axios.get(URL),
  getById: (id) => axios.get(`${URL}/${id}`),
  create: (data) => axios.post(URL, data),
  update: (id, data) => axios.put(`${URL}/${id}`, data),
  delete: (id) => axios.delete(`${URL}/${id}`)
};