// src/components/FacilityMap.test.tsx

import React from 'react';
import { render, screen } from '@testing-library/react';
import FacilityMap from './FacilityMap';
import useFacilities from '../hooks/useFacilities';

// Mock the useFacilities hook
jest.mock('../hooks/useFacilities');
const mockUseFacilities = useFacilities as jest.MockedFunction<typeof useFacilities>;

// Mock react-leaflet components
jest.mock('react-leaflet', () => ({
    MapContainer: ({ children }: { children: React.ReactNode }) => <div data-testid="map-container">{children}</div>,
    TileLayer: () => <div data-testid="tile-layer" />,
    Marker: ({ children }: { children: React.ReactNode }) => <div data-testid="marker">{children}</div>,
    Popup: ({ children }: { children: React.ReactNode }) => <div data-testid="popup">{children}</div>,
}));

jest.mock('react-leaflet-cluster', () => ({
    __esModule: true,
    default: ({ children }: { children: React.ReactNode }) => <div data-testid="cluster-group">{children}</div>,
}));

jest.mock('leaflet', () => ({
    Icon: {
        Default: {
            prototype: { _getIconUrl: '' },
            mergeOptions: jest.fn(),
        },
    },
}));

const mockFacilities = [
    {
        uniqueId: '1',
        facilityName: 'Test School A',
        fullAddress: '123 Main St, Toronto, ON',
        facilityType: 'Public School',
        latitude: 43.65,
        longitude: -79.38,
    },
    {
        uniqueId: '2',
        facilityName: 'Test School B',
        fullAddress: '456 Oak Ave, Ottawa, ON',
        facilityType: 'Private School',
        latitude: 45.42,
        longitude: -75.69,
    },
];

describe('FacilityMap', () => {
    test('displays loading message while fetching facilities', () => {
        mockUseFacilities.mockReturnValue({
            facilities: [],
            loading: true,
            error: null,
        });

        render(<FacilityMap />);
        expect(screen.getByText('Loading facilities...')).toBeInTheDocument();
    });

    test('displays error message when fetch fails', () => {
        mockUseFacilities.mockReturnValue({
            facilities: [],
            loading: false,
            error: 'Network error',
        });

        render(<FacilityMap />);
        expect(screen.getByText('Error loading facilities: Network error')).toBeInTheDocument();
    });

    test('renders map container when facilities load successfully', () => {
        mockUseFacilities.mockReturnValue({
            facilities: mockFacilities,
            loading: false,
            error: null,
        });

        render(<FacilityMap />);
        expect(screen.getByTestId('map-container')).toBeInTheDocument();
    });

    test('renders a marker for each facility', () => {
        mockUseFacilities.mockReturnValue({
            facilities: mockFacilities,
            loading: false,
            error: null,
        });

        render(<FacilityMap />);
        const markers = screen.getAllByTestId('marker');
        expect(markers).toHaveLength(2);
    });

    test('displays facility name in popup', () => {
        mockUseFacilities.mockReturnValue({
            facilities: mockFacilities,
            loading: false,
            error: null,
        });

        render(<FacilityMap />);
        expect(screen.getByText('Test School A')).toBeInTheDocument();
        expect(screen.getByText('Test School B')).toBeInTheDocument();
    });

    test('displays facility address and type in popup', () => {
        mockUseFacilities.mockReturnValue({
            facilities: mockFacilities,
            loading: false,
            error: null,
        });

        render(<FacilityMap />);
        expect(screen.getByText('123 Main St, Toronto, ON')).toBeInTheDocument();
        expect(screen.getByText('Public School')).toBeInTheDocument();
    });

    test('renders no markers when facilities array is empty', () => {
        mockUseFacilities.mockReturnValue({
            facilities: [],
            loading: false,
            error: null,
        });

        render(<FacilityMap />);
        expect(screen.getByTestId('map-container')).toBeInTheDocument();
        expect(screen.queryAllByTestId('marker')).toHaveLength(0);
    });
});
