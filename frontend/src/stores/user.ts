import {defineStore} from 'pinia'
import {useCookies} from '@vueuse/integrations/useCookies'
import {Type} from '@/assets/js/AccountType'

const cookies = useCookies()
export const useUser = defineStore('user', {
    state: () => {
        const session = cookies.get('session')
        if (session === undefined) {
            return { name: null, token: null, role: null, isAuthenticated: false }
        }
        return { name: session.name, token: session.token, role: session.role, isAuthenticated: true}
    },
    actions: {
        login(name, token, role) {
            console.log(role)
            const currentDate = new Date()
            this.name = name
            this.token = token
            this.role = role
            this.isAuthenticated = true
            const session = {name: name, token: token, role: role}
            cookies.set('session', session, {expires: new Date(currentDate.getTime() + 3600 * 1000)})
        },
        logout() {
            this.name = null
            this.token = null
            this.role = null
            this.isAuthenticated = false
            cookies.remove('session')
        },
        isAdmin () {
            return this.role === Type.ADMINISTRATOR
        }
    },
})