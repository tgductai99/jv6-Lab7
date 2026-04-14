import axios from "axios";

const URL = "http://localhost:8080/api/categories";

export default {
  getAll: () => axios.get(URL),
  getById: (id) => axios.get(`${URL}/${id}`),
  create: (data) => axios.post(URL, data),
  update: (id, data) => axios.put(`${URL}/${id}`, data),
  delete: (id) => axios.delete(`${URL}/${id}`)
};