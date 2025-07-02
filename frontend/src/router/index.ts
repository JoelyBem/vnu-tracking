import Login from '@/views/Login.vue';
import {createWebHistory, createRouter} from 'vue-router';
import Administrators from '@/views/users/Administrators.vue'
import Voluntaires from '@/views/users/Voluntaires.vue'
import Base from '@/layouts/Base.vue'
import {useUser} from '@/stores/user'

const routes = [
    {
        name: 'Login',
        path: '/admin/login',
        component: Login,
        meta: {
            requiresAuth: false,
        }
    },
    {
        path: '/admin/',
        component: Base,
        meta: {
            requiresAuth: true
        },
        children: [
            {
                name: 'AdministratorList',
                path: 'users/administrators',
                component: Administrators,
            }
        ]
    },
    {
        path: '/users/',
        component: Base,
        children: [
            {
                path: 'voluntaires',
                component: Voluntaires,
            }
        ]
    }
];

const router = createRouter({history: createWebHistory(), routes: routes});

router.beforeEach((to, from, next) => {
    const userStore = useUser()
    if (to.name === 'Login' && userStore.isAuthenticated) next({ name: 'AdministratorList' })

    if (to.meta.requiresAuth && !userStore.isAuthenticated) next({ name: 'Login' })
    else next()
})

export default router;