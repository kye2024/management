import React, { useState } from 'react';
import { View, TextInput, Button, Alert } from 'react-native';
import AsyncStorage from '@react-native-async-storage/async-storage';
export default function LoginScreen({ onLogin }: { onLogin: () => void }) {
  const [email, setEmail] = useState('user@example.com');
  const [password, setPassword] = useState('password');
  const call = async (path: 'login' | 'register') => {
    const res = await fetch(`http://10.0.2.2:8080/auth/${path}`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ email, password }),
    });
    const data = await res.json();
    if (data.token) {
      await AsyncStorage.setItem('token', data.token);
      onLogin();
    } else if (data.ok) {
      Alert.alert('Registered. Now login.');
    } else {
      Alert.alert('Error', JSON.stringify(data));
    }
  };
  return (
    <View style={{ padding: 24, gap: 12, marginTop: 80 }}>
      <TextInput
        placeholder="Email"
        value={email}
        onChangeText={setEmail}
        style={{ borderWidth: 1, padding: 8 }}
      />
      <TextInput
        placeholder="Password"
        secureTextEntry
        value={password}
        onChangeText={setPassword}
        style={{ borderWidth: 1, padding: 8 }}
      />
      <Button title="Login" onPress={() => call('login')} />
      <Button title="Register" onPress={() => call('register')} />
    </View>
  );
}
