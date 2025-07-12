class Agency {
    id: number
    name: string

    constructor(id: number, name: string) {
        this.id = id
        this.name = name
    }

    static fromData(data: object) {
        return new Agency(data.id, data.name)
    }

    static parse(data: List<object>) {
        return data.map(r => this.fromData(r))
    }
}

export default Agency