
import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { environment } from '../../../environments/environment';
import { Observable } from 'rxjs';
import { Policy } from '../interfaces/policy.interface';

@Injectable({providedIn: 'root'})
export class PolicyService {

  //Inyectamos objeto HttpClient
  private http = inject(HttpClient);

  //Almacenamos la URL del environment
  private URL = environment.API_REST_URL + '/policies';

  //Obtenemos todas las pólizas
  getPolicies():Observable<Policy[]> {
    return this.http.get<Policy[]>(this.URL);
  }

  //Obtenemos la póliza por su policyNumber
  getPolicyById(policyNumber: number):Observable<Policy> {
    return this.http.get<Policy>(`${this.URL}/${policyNumber}`);
  }

  //Insertar póliza nueva
  createPolicy(policy: Policy):Observable<Policy> {
    return this.http.post<Policy>(this.URL, policy);
  }

  //Actualizar una póliza
  updatePolicy(policyNumber: number, policy:Policy):Observable<Policy>{
    return this.http.put<Policy>(`${this.URL}/${policyNumber}`, policy);
  }

  //Eliminar poliza
  deletePolicy(policyNumber:number):Observable<void> {
    return this.http.delete<void>(`${this.URL}/${policyNumber}`);
  }


}
