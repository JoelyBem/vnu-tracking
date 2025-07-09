import axios from '@/api/axios'
import Voluntary from '@/api/Voluntary'

const GET_VOLUNTEERS = '/admin/user/voluntaries'

export function useAdminApi() {
    async function getVolunteers() {
        const response = await axios.get(GET_VOLUNTEERS)
        return Voluntary.parse(response.data)
    }

    return { getVolunteers }
}