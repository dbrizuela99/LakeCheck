//TypeScript type for the lake response from backend

export type Lake = {
    id:number;
    name:string;
    latitude:number;
    longitude:number;
    normalLevel:number;
    //can be null so make sure
    currentLevel:number|null;
    measuredAt:string|null;
}

//type for the reading API response
export type Reading = {
    value:number;
    measuredAt:string;
}
