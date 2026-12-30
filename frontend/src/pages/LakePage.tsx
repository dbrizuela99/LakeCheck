//to get the Id for the lake item
import {Link, useParams} from "react-router";
import {useEffect, useState} from "react";
import type {Lake} from "../types.ts";
import {API_URL} from "../config.ts";
import LakeCard from "../components/LakeCard.tsx";


function LakePage() {

    //grab the id from the URL
    const {id} = useParams();

    //now make a state for one Lake (the lake that we need to display initially null)
    const [lake, setLake] = useState<Lake | null>(null);

    //another state to handle error from the API call
    const [notFound, setNotFound] = useState(false);


    //fetch the lake data from the backend API (and rewrites only if id changes)
    useEffect(() => {
        //reset for in-between loads
        setNotFound(false);
        setLake(null);
        fetch(`${API_URL}/api/lakes/${id}`).then(response => {
            if (!response.ok) {
                setNotFound(true);
                return null;
            }
            return response.json();
        })
            .then(data => {
                if (data) setLake(data)
            })
    }, [id]);

    //if not found then that lake DNE so make it return an exit
    if (notFound) {
        return <p>Lake not found. <Link to={"/"}> Back to all lakes </Link></p>
    }
    //if it is null show that we are loading since the promise might be waiting
    if (lake === null) {
        return <p>Loading...</p>
    }

    return (

        //reuse LakeCard since it is the same data
        <>
            <div>
                <Link to={"/"}> Back</Link>
            </div>
            <div>
                <LakeCard lake={lake}/>
            </div>
        </>


    )
}


export default LakePage