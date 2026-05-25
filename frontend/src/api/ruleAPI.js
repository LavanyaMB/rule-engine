import axios from 'axios'

const API_BASE_URL = 'http://localhost:8080/api/rules'

const axiosInstance = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
})

export const ruleAPI = {
  createRule: (ruleData) => axiosInstance.post('/', ruleData),
  getAllRules: () => axiosInstance.get('/'),
  getRuleById: (id) => axiosInstance.get(`/${id}`),
  getActiveRules: () => axiosInstance.get('/active'),
  getRulesByStatus: (status) => axiosInstance.get(`/status/${status}`),
  searchRules: (keyword) => axiosInstance.get('/search', { params: { keyword } }),
  updateRule: (id, ruleData) => axiosInstance.put(`/${id}`, ruleData),
  toggleRuleStatus: (id) => axiosInstance.patch(`/${id}/toggle`),
  deleteRule: (id) => axiosInstance.delete(`/${id}`),
  evaluateRule: (ruleId, context) => axiosInstance.post('/evaluate', { ruleId, context }),
  evaluateAllRules: (context) => axiosInstance.post('/evaluate-all', { context }),
  healthCheck: () => axiosInstance.get('/health'),
}

export default ruleAPI
