export interface DataReponse {
    count: number;
    response: string;
    errorCode: string;
    errorDescription: string;
    apiTraceId: string;
    data: any;
}


export interface DataResponseCount extends Omit<DataReponse, 'data'> {
    data: number;
}