import Administrators from '@/views/users/Administrators.vue'
import Voluntaires from '@/views/users/Voluntaires.vue'
import Managers from '@/views/users/Managers.vue'
import Agencies from '@/views/users/Agencies.vue'

export const AdminRoutes = [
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
];