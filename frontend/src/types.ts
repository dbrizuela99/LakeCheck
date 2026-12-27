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
