import {useEffect, useState} from 'react'
import './App.css'

//TypeScript type for the lake response from backend
type Lake = {
  id:number;
  name:string;
  latitude:number;
  longitude:number;
  normalLevel:number;
  //can be null so make sure
  currentLevel:number|null;
  measuredAt:string|null;
}
function App() {

  // a list of lakes
  const [lakes, setLake] = useState<Lake[]>([]);

  //run this code only once using [] for it to stop looping
  useEffect(() => {
    fetch("https://lakecheck.onrender.com/api/lakes")
        .then(response => response.json())
        .then(data => setLake(data))
  }, [])

  return (
    <>
      <h1>LakeCheck</h1>
      <p>{lakes.length}</p>
      <ul>
        {/* unordered list */}
        {lakes.map(lake => (
            <li key={lake.id}>{lake.name}, latitude: {lake.latitude} longitude {lake.longitude},
              normal water level: {lake.normalLevel}, current water level: {lake.currentLevel}
               measured at: {lake.measuredAt}</li>
        ))
        }
      </ul>
    </>



  )
}

export default App
