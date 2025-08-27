import React, { useState } from 'react';
import { ApolloProvider } from '@apollo/client';
import { client } from './graphql/client';
import LoginScreen from './screens/LoginScreen';
import Dashboard from './screens/Dashboard';
import { View } from 'react-native';
export default function App() {
  const [authed, setAuthed] = useState(false);
  return (
    <ApolloProvider client={client}>
      <View style={{ flex: 1 }}>
        {authed ? (
          <Dashboard onLogout={() => setAuthed(false)} />
        ) : (
          <LoginScreen onLogin={() => setAuthed(true)} />
        )}
      </View>
    </ApolloProvider>
  );
}
