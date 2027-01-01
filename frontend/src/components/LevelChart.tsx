import {ResponsiveContainer, LineChart, Line, XAxis, YAxis, Tooltip, ReferenceLine} from 'recharts';
import type {Reading} from "../types.ts";


//one prop for both one for the readings and one for the normal level

//readings will be from a Reading array
type LevelChartProp = {
    readings: Reading[]
    normalLevel:number
}



//function with the parameters of the types
function LevelChart({ readings, normalLevel }:LevelChartProp){


    //first check if there are more than enough readings for the chart
    if(readings.length < 2){
        return <p>Not enough data yet!</p>;
    }

    return (
            <ResponsiveContainer width="100%" height={300} >
                <LineChart data={readings}>

                    {/* format the measured at to a legible value */}
                    <XAxis dataKey="measuredAt" tickFormatter={(value) =>
                        new Date(value).toLocaleString([], {
                        month: "short", day: "numeric"
                    })} minTickGap={50}/>


                    {/* have the Y axis be in range of the normal level as well not just the DP values */}
                    <YAxis domain={[(dataMin : number) => Math.floor(Math.min(dataMin, normalLevel)),
                        (dataMax : number) => Math.ceil(Math.max(dataMax, normalLevel))]}
                           tickFormatter={(value) =>
                    {
                        return `${value} ft`
                    }}/>

                    {/* little pop up for the exact time it was recorder */}
                    <Tooltip labelFormatter={(value) =>
                        new Date(String(value)).toLocaleString([], {
                        month: "short", day: "numeric", hour: "numeric", minute: "2-digit"
                    })} formatter={(reading) => {return `${reading} ft`}}/>


                    <Line type="monotone" dataKey="value" dot={false} />

                    {/* Line for the normal water level in red */}
                    <ReferenceLine y={normalLevel}  stroke="red" strokeDasharray="10 5"
                                   label={{value: 'Normal Level', position:'insideTopRight'}} />

                </LineChart>
            </ResponsiveContainer>
    )
}

export default LevelChart