import {defineStore} from 'pinia'
import {useCookies} from '@vueuse/integrations/useCookies'

const cookies = useCookies()
export const useUser = defineStore('user', {
    state: () => {
        const session = cookies.get('session')
        if (session === undefined) {
            return { name: null, token: null, isAuthenticated: false }
        }
        return { name: session.name, token: session.token, isAuthenticated: true}
    },
    actions: {
        login(name, token) {
            const currentDate = new Date()
            this.name = name
            this.token = token
            this.isAuthenticated = true
            const session = {name: name, token: token}
            cookies.set('session', session, {expires: new Date(currentDate.getTime() + 3600 * 1000)})
        },
        logout() {
            this.name = null
            this.token = null
            this.isAuthenticated = false
            cookies.remove('session')
        },
    },
})