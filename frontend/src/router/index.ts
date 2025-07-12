import Login from '@/views/Login.vue';
import {createWebHistory, createRouter} from 'vue-router';
import Administrators from '@/views/users/Administrators.vue'
import Voluntaires from '@/views/users/Voluntaires.vue'
import Base from '@/layouts/Base.vue'
import Managers from '@/views/users/Managers.vue'

const routes = [
    { path: '/admin/login', component: Login },
    {
        path: '/admin/',
        component: Base,
        children: [
            {
                path: 'users/administrators',
                component: Administrators,
            },
            {
                path: 'users/managers',
                component: Managers,
            },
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

export default router;