'use client';
import { ApolloProvider, gql, useQuery } from '@apollo/client';
import { client } from '../../lib/apollo-client';
const PLANS = gql`
  query {
    workoutPlans {
      id
      name
      exercises
    }
  }
`;
const ME = gql`
  query {
    me {
      id
      email
      role
    }
  }
`;
function MembersContent() {
  const { data: meData } = useQuery(ME);
  const { data } = useQuery(PLANS);
  return (
    <div>
      <h2>Me</h2>
      <pre>{JSON.stringify(meData, null, 2)}</pre>
      <h2>Workout Plans</h2>
      <pre>{JSON.stringify(data, null, 2)}</pre>
    </div>
  );
}
export default function MembersPage() {
  return (
    <ApolloProvider client={client}>
      <MembersContent />
    </ApolloProvider>
  );
}
