import React from 'react';
import { render, screen } from '@testing-library/react';
import App from './App';

test('renders the main JadeEd heading', () => {
  render(<App />);
  const heading = screen.getByRole('heading', {
    level: 1,
    name: 'JadeEd',
  });
  expect(heading).toBeInTheDocument();
});
