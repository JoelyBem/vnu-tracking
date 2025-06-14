import Login from '@/views/Login.vue';
import {createWebHistory, createRouter} from 'vue-router';
import Administrators from '@/views/users/Administrators.vue'
import Base from '@/layouts/Base.vue'

const routes = [
    { path: '/admin/login', component: Login },
    {
        path: '/admin/',
        component: Base,
        children: [
            {
                path: 'users/administrators',
                component: Administrators,
            }
        ]
    },
];

const router = createRouter({history: createWebHistory(), routes: routes});

export default router;