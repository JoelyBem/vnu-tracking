class Voluntary {
    identificationNumber: number;
    firstName: string;
    lastName: string;
    hostAgency: string;
    dutyStation: string;
    sex: string;

    constructor (identificationNumber: number, firstname: string, lastName: string, hostAgency: string, dutyStation: string, sex: string) {
        this.identificationNumber = identificationNumber;
        this.firstName = firstname;
        this.lastName = lastName;
        this.hostAgency = hostAgency;
        this.dutyStation = dutyStation;
        this.sex = sex;
    }

    static fromData(data: undefined) {
        return new Voluntary(data.identification_number, data.first_name, data.last_name, data.host_agency, data.duty_station, data.sex);
    }

    static parse(data: List<undefined>) {
        return data.map(r => this.fromData(r))
    }
}

export default Voluntary;