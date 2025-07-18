import axios from '@/api/axios'
import Voluntary from '@/assets/js/Voluntary'
import Agency from '@/assets/js/Agency'
import Manager from '@/assets/js/Manager'

const GET_VOLUNTEERS = '/admin/user/voluntaries'
const GET_AGENCIES = '/admin/user/agencies'
const ADD_AGENCY = '/admin/user/agencies/add'
const GET_MANAGERS = '/admin/user/managers'
const ADD_MANAGER = '/admin/user/managers/add';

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

    async function getManagers( firstName: string | null = null, lastName: string | null = null, isEnabled: string | null = 'ALL', hostAgency: string | null = null): Promise<List<Manager>> {
        const response = await axios.get(GET_MANAGERS, {
            params: {
            first_name: firstName,
            last_name: lastName,
            is_enabled: isEnabled,
            host_agency: hostAgency,
            },
        });

        return Manager.parse(response.data);
    }

    

<<<<<<< HEAD
    async function addManager(data: {
        firstName: string;
        lastName: string;
        userName: string;
        sex: string;
        identificationNumber: number;
        password: string;
        hostAgency: string;
    }) {
    await axios.post(ADD_MANAGER, {
            first_name: data.firstName,
            last_name: data.lastName,
            user_name: data.userName,
            sex: data.sex,
            identification_number: data.identificationNumber,
            password: data.password,
            host_agency: data.hostAgency,
    });
=======
    async function addManager(firstName: string,lastName: string,userName: string,sex: string,identificationNumber: number,password: string,hostAgency: string) {
        await axios.post(ADD_MANAGER, {
            first_name: firstName,
            last_name: lastName,
            user_name: userName,
            sex: sex,
            identification_number: identificationNumber,
            password: password,
            host_agency: hostAgency,
        });
>>>>>>> 4a25645 (resolved conflict)
    }




    return { getVolunteers, getAgencies, addAgency ,getManagers , addManager}
}