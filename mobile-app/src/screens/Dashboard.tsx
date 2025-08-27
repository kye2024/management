import React from 'react';
import { View, Button, Text } from 'react-native';
import { gql, useQuery } from '@apollo/client';
const ME = gql`
  query {
    me {
      id
      email
      role
    }
  }
`;
export default function Dashboard({ onLogout }: { onLogout: () => void }) {
  const { data } = useQuery(ME);
  return (
    <View style={{ padding: 24, gap: 12, marginTop: 80 }}>
      <Text>Welcome!</Text>
      <Text>{JSON.stringify(data)}</Text>
      <Button title="Logout" onPress={onLogout} />
    </View>
  );
}
