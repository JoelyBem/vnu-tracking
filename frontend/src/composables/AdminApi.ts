import axios from '@/api/axios'
import Voluntary from '@/api/Voluntary'

const GET_VOLUNTEERS = '/admin/user/voluntaries'

export function useAdminApi() {
    async function getVolunteers(firstName: string|null = null, lastName: string|null = null, isEnabled: string|null = 'ALL', dutyStation: string|null = null) {
        const response = await axios.get(GET_VOLUNTEERS, {
            params: {
                first_name: firstName,
                last_name: lastName,
                is_enabled: isEnabled,
                duty_station: dutyStation,
            }
        })
        return Voluntary.parse(response.data)
    }

    return { getVolunteers }
}