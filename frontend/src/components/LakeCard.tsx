import type {Lake} from "../types.ts";

//Prop so that we can pull out the "lake" object
type LakeCardProps = {
    lake: Lake;
};

//a function that displays the lake info passed from the App.tsx lake API call (all the logic goes here)
function LakeCard({lake} :LakeCardProps ){

    //have an early return if the current level is null
    if(lake.currentLevel === null || lake.measuredAt == null){
        return (
            <div>
                <h2>{lake.name}</h2>
                <p>Unknown water level</p>
            </div>
        );
    }

    //now the null check is done so both current level and measured at are non-null
    const diff = (lake.currentLevel - lake.normalLevel)
    return (
        <div>
            <h2>{lake.name}</h2>
            <p> Current Water Level: {lake.currentLevel} ft</p>
            {/* show the diff if positive or negative depends on above or below */}
            {diff >=0 ? <p> {diff.toFixed(1)} ft above normal </p>:
                <p>{Math.abs(diff).toFixed(1)} ft below normal</p>}
            <p> Measured on: {new Date(lake.measuredAt).toLocaleString([], {
                month: "short", day: "numeric", year: "numeric", hour: "numeric", minute: "2-digit"
            })}</p>
        </div>
    )
}

export default LakeCard