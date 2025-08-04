
export type RawManager = {
    identification_number: number;
    first_name: string;
    last_name: string;
    username: string;
    host_agency: string;
    sex: string;
};

class Manager {
    identificationNumber: number;
    firstName: string;
    lastName: string;
    userName: string;
    hostAgency: string;
    sex: string;

    constructor(
        identificationNumber: number,
        firstName: string,
        lastName: string,
        userName: string,
        hostAgency: string,
        sex: string
    ) {
        this.identificationNumber = identificationNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.userName = userName;
        this.hostAgency = hostAgency;
        this.sex = sex;
    }

    static fromData(data: RawManager): Manager {
        return new Manager(
            data.identification_number,
            data.first_name,
            data.last_name,
            data.username,
            data.host_agency,
            data.sex
        );
    }

    static parse(data: RawManager[]): Manager[] {
        return data.map((r) => this.fromData(r));
    }
}

export default Manager;
