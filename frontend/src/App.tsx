import {useEffect, useState} from 'react'
import './App.css'
import type { Lake } from './types';
import LakeCard from "./components/LakeCard.tsx";
import LakeMap from "./components/LakeMap.tsx";

// for the API URL as an enviroment variable with a default
const API_URL = import.meta.env.VITE_API_URL ?? "https://lakecheck.onrender.com"
function App() {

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
                <LakeCard key={lake.id} lake={lake} />
            ))}
        </>
    );
}

export default App
