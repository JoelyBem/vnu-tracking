import axios from 'axios'

const baseUrl = 'http://localhost/api'

export const Api = {
    authenticate(username: string, password: string) {
        return axios.post(baseUrl + '/login', {
            username: username,
            password: password,
        })
    },
}