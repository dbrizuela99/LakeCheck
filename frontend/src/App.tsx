import HomePage from "./pages/HomePage.tsx";
import './App.css'
import {Routes, Route} from "react-router";
import LakePage from "./pages/LakePage.tsx";

function App(){
    return (
        //Wrap with Routes to route to a specific page depending on the path
        <Routes>
            <Route path={"/"} element={<HomePage/>}/>
            <Route path={"/lakes/:id"} element={<LakePage />}/>
        </Routes>
    )
}

export default App