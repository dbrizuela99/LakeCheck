//imports from the react-leaflet
import { MapContainer, TileLayer, Marker, Popup} from 'react-leaflet';
import type {Lake} from "../types";

//Prop so that we can pull out the "lakes" object array
type LakeMapProp = {
    lakes: Lake[];
};


function LakeMap({lakes}: LakeMapProp){
    return (
        <MapContainer center = {[32.78, -96.8]} zoom={9} style={{height: '400px'}}>
            <TileLayer
                url={"https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png"}
                attribution='&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors'
                />
            {/* now use a map function to map each lake and drop a pin there the key of each mapped item being the id */}
            {lakes.map(lake => (
                <Marker key={lake.id} position={[lake.latitude, lake.longitude]}>
                    <Popup>
                        <div>
                            Lake {lake.name}
                        </div>
                        <div>
                            Current level: {
                            lake.currentLevel === null ? "No data yet" : `${lake.currentLevel} ft`
                        }
                        </div>
                    </Popup>
                </Marker>
            ))}
        </MapContainer>
    );
}

export default LakeMap