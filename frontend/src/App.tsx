import {useEffect, useState} from 'react'
import './App.css'
import type { Lake } from './types';
import LakeCard from "./components/LakeCard.tsx";
import LakeMap from "./components/LakeMap.tsx";


function App() {

  // a list of lakes
  const [lakes, setLake] = useState<Lake[]>([]);

  //run this code only once using [] for it to stop looping
  useEffect(() => {
      //fetch from the backend API
    fetch("https://lakecheck.onrender.com/api/lakes")
        .then(response => response.json())
        .then(data => setLake(data))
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
