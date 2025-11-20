export interface User {
  userId?: number;
  firstName: string;
  lastName: string;
  email: string;
  userPassword: string;
  createdAt?: string;
  lastAccess?: string | null;
}
