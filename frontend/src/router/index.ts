import Login from '@/views/Login.vue';
import {createWebHistory, createRouter} from 'vue-router';
import Administrators from '@/views/users/Administrators.vue'
import Voluntaires from '@/views/users/Voluntaires.vue'
import Volunteer from '@/views/volunteer/PresenceRegister.vue'
import Conge from '@/views/volunteer/Leave.vue';
import Demande from '@/views/volunteer/LeaveRequest.vue';
import Base from '@/layouts/Base.vue'
import Managers from '@/views/users/Managers.vue'
import {useUser} from '@/stores/user'
import Agencies from '@/views/users/Agencies.vue'
import UserPanel from '@/layouts/UserPanel.vue';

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
                name: 'administrators',
                path: 'users/administrators',
                component: Administrators,
            },
            {
                path: 'users/managers',
                name: 'managers',
                component: Managers,
            },
            {
                path: 'users/voluntaires',
                name: 'voluntaries',
                component: Voluntaires,
            },
            {
                path: 'users/agencies',
                name: 'agencies',
                component: Agencies,
            },
        ]
    },
    {
        path: '/volunteer/',
        component: UserPanel,
        meta: {
            requiresAuth: true
        },
        children: [
            {
                path: 'users/leave',
                name: 'conge',
                component: Conge,
            },
            {
                path: 'users/request',
                name: 'demande',
                component: Demande,
            },
            {
                path: 'users/presence',
                name: 'presence',
                component: Volunteer,
            },
        ]
    },
];

const router = createRouter({history: createWebHistory(), routes: routes});

router.beforeEach((to, from, next) => {
    const userStore = useUser()
    if (to.name === 'Login' && userStore.isAuthenticated) next({ name: 'AdministratorList' })

    if (to.meta.requiresAuth && !userStore.isAuthenticated) next({ name: 'Login' })
    else next()
})

export default router;