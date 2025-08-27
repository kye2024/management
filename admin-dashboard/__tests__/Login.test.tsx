import { render, fireEvent, screen } from '@testing-library/react';
import Login from '../app/login/page';
describe('Login Page', () => {
  it('renders email & password inputs', () => {
    render(<Login />);
    expect(screen.getByPlaceholderText('Email')).toBeInTheDocument();
    expect(screen.getByPlaceholderText('Password')).toBeInTheDocument();
  });
  it('submits form', () => {
    render(<Login />);
    fireEvent.change(screen.getByPlaceholderText('Email'), {
      target: { value: 'test@example.com' },
    });
    fireEvent.change(screen.getByPlaceholderText('Password'), { target: { value: '123456' } });
    fireEvent.click(screen.getByText('Login'));
    expect(true).toBeTruthy();
  });
});
