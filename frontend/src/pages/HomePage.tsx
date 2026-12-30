import {useEffect, useState} from 'react'
import type { Lake } from '../types';
import LakeCard from "../components/LakeCard.tsx";
import LakeMap from "../components/LakeMap.tsx";
import {API_URL} from "../config.ts";
import {Link} from "react-router";



function HomePage() {

    // a list of lakes
    const [lakes, setLakes] = useState<Lake[]>([]);

    //run this code only once using [] for it to stop looping
    useEffect(() => {
        //fetch from the backend API
        fetch(`${API_URL}/api/lakes`)
            .then(response => response.json())
            .then(data => setLakes(data))
    }, [])


    return (
        <>
            <h1>LakeCheck</h1>

            <LakeMap lakes={lakes} />
            {/* map each lake into a card key being the id and the lake being the lake using the component LakeCard*/}
            {lakes.map(lake => (

                //make each lake card clickable (in order to enter to that lake
                <Link to={`/lakes/${lake.id}`} key={lake.id}>
                    <LakeCard lake={lake} />
                </Link>

            ))}
        </>
    );
}

export default HomePage
