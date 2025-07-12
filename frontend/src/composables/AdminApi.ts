import axios from '@/api/axios'
import Voluntary from '@/assets/js/Voluntary'
import Agency from '@/assets/js/Agency'

const GET_VOLUNTEERS = '/admin/user/voluntaries'
const GET_AGENCIES = '/admin/user/agencies'
const ADD_AGENCY = '/admin/user/agencies/add'

export function useAdminApi() {
    async function getVolunteers(firstName: string|null = null, lastName: string|null = null, isEnabled: string|null = 'ALL', dutyStation: string|null = null): Promise<List<Voluntary>> {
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

    async function getAgencies(): Promise<List<Agency>> {
        const response = await axios.get(GET_AGENCIES)

        return Agency.parse(response.data)
    }

    async function addAgency(name: string) {
        await axios.post(ADD_AGENCY, {
            name: name,
        })
    }

    return { getVolunteers, getAgencies, addAgency }
}