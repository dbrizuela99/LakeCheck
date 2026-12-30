//imports from the react-leaflet
import { MapContainer, TileLayer, Marker, Popup} from 'react-leaflet';
import type {Lake} from "../types";

//imports for the missing icon
import L from 'leaflet';
import markerIcon from 'leaflet/dist/images/marker-icon.png';
import markerIcon2x from 'leaflet/dist/images/marker-icon-2x.png';
import markerShadow from 'leaflet/dist/images/marker-shadow.png';
import {Link} from "react-router";

//Prop so that we can pull out the "lakes" object array
type LakeMapProp = {
    lakes: Lake[];
};

//make the icon
const pinIcon = L.icon({
    iconUrl: markerIcon,
    iconRetinaUrl: markerIcon2x,
    shadowUrl: markerShadow,
    iconSize: [25, 41],
    iconAnchor: [12, 41],
    popupAnchor: [1, -34],
    shadowSize: [41, 41],
});


function LakeMap({lakes}: LakeMapProp){
    return (
        <MapContainer center = {[32.78, -96.8]} zoom={9} style={{height: '400px'}}>
            <TileLayer
                url={"https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png"}
                attribution='&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors'
                />
            {/* now use a map function to map each lake and drop a pin there the key of each mapped item being the id */}
            {lakes.map(lake => (
                <Marker key={lake.id} position={[lake.latitude, lake.longitude]} icon ={pinIcon}>
                    <Popup>
                        <div>
                            Lake {lake.name}
                        </div>
                        <div>
                            Current level: {
                            lake.currentLevel === null ? "No data yet" : `${lake.currentLevel} ft`
                        }
                        </div>
                        <div>
                            <Link to={`/lakes/${lake.id}`}>View lake</Link>
                        </div>
                    </Popup>
                </Marker>
            ))}
        </MapContainer>
    );
}

export default LakeMap