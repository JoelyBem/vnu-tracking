import Login from '@/views/Login.vue';
import {createWebHistory, createRouter} from 'vue-router';
import Base from '@/layouts/Base.vue'
import {useUser} from '@/stores/user'
import {AdminRoutes} from './admin'
import {Type} from '@/assets/js/AccountType'
import AccessDenied from '@/views/AccessDenied.vue'
import {VolunteerRoutes} from '@/router/volunteer'

const routes = [
    {
        name: 'Login',
        path: '/login',
        component: Login,
        meta: {
            requiresAuth: false,
        }
    },
    {
        path: '/access-denied',
        component: Base,
        children: [
            {
                name: 'access-denied',
                path: '',
                component: AccessDenied,
            },
        ],
    },
    {
        path: '/admin/',
        component: Base,
        meta: {
            requiresAuth: true,
            role: Type.ADMINISTRATOR,
        },
        children: AdminRoutes
    },
    {
        path: '/volunteer/',
        component: Base,
        meta: {
            requiresAuth: true,
            role: Type.VOLUNTEER,
        },
        children: VolunteerRoutes,
    },
];

const router = createRouter({history: createWebHistory(), routes: routes});

router.beforeEach((to, from) => {
    const user = useUser()
    if (to.meta.requiresAuth && !user.isAuthenticated) {
        return { name: 'Login' }
    }

    if (to.meta.requiresAuth && user.isAuthenticated && to.meta.role !== null && user.role !== to.meta.role) {
        return { name: 'access-denied' }
    }
})

export default router;