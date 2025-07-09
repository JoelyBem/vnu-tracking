import axios from 'axios';

const instance = axios.create({
    baseURL: 'http://localhost/api',
    timeout: 5000,
})

instance.interceptors.request.use((config) => {
    const session = getCookieByName('session')
    if (session === null) {
        return config;
    }
    const token = JSON.parse(decodeURIComponent(session))['token']
    console.log(token)
    if (token) {
        config.headers['Authorization'] = `Bearer ${token}`;
    }
    return config;
})

function getCookieByName(name) {
    const cookies = document.cookie.split(";");
    for (let cookie of cookies) {
        cookie = cookie.trim();
        if (cookie.startsWith(name + "=")) {
            return cookie.substring(name.length + 1);
        }
    }
    return null;
}

export default instance;