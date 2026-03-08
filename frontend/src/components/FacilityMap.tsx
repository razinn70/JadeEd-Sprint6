import React from 'react';
import { MapContainer, TileLayer, Marker, Popup } from 'react-leaflet';
import MarkerClusterGroup from 'react-leaflet-cluster';
import 'leaflet/dist/leaflet.css';
import L from 'leaflet';
import useFacilities from '../hooks/useFacilities';

// eslint-disable-next-line @typescript-eslint/no-explicit-any
delete (L.Icon.Default.prototype as any)._getIconUrl;
L.Icon.Default.mergeOptions({
    iconRetinaUrl: require('leaflet/dist/images/marker-icon-2x.png'),
    iconUrl: require('leaflet/dist/images/marker-icon.png'),
    shadowUrl: require('leaflet/dist/images/marker-shadow.png'),
});

const CANADA_CENTER: [number, number] = [56.1304, -106.3468];
const CANADA_ZOOM = 4;

function FacilityMap() {
    const { facilities, loading, error } = useFacilities();

    if (loading) {
        return <div style={styles.status}>Loading facilities...</div>;
    }
    if (error) {
        return <div style={styles.status}>Error loading facilities: {error}</div>;
    }

    return (
        <MapContainer
            center={CANADA_CENTER}
            zoom={CANADA_ZOOM}
            style={styles.map}
        >
            <TileLayer
                attribution='&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors'
                url="https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png"
            />
            <MarkerClusterGroup chunkedLoading>
                {facilities.map((facility) => (
                    <Marker
                        key={facility.uniqueId}
                        position={[facility.latitude, facility.longitude]}
                    >
                        <Popup>
                            <strong>{facility.facilityName}</strong>
                            <br />
                            {facility.fullAddress}
                            <br />
                            <em>{facility.facilityType}</em>
                        </Popup>
                    </Marker>
                ))}
            </MarkerClusterGroup>
        </MapContainer>
    );
}

const styles: Record<string, React.CSSProperties> = {
    map: {
        height: '100vh',
        width: '100%',
    },
    status: {
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        height: '100vh',
        fontSize: '1.2rem',
        color: '#333',
    },
};

export default FacilityMap;