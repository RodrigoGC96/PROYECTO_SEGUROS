import { MatCard, MatCardContent } from '@angular/material/card';
import { MatButton } from '@angular/material/button';
import { MatIcon } from '@angular/material/icon';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { MatTableModule } from '@angular/material/table';
import { ChangeDetectionStrategy, Component, computed, inject, signal } from '@angular/core';
import { Policy } from '../../interfaces/policy.interface';
import { PolicyService } from '../../services/policyService.service';
import { AuthService } from '../../../auth/services/authService.service';

@Component({
  selector: 'app-policies-list',
  imports: [
      CommonModule,
      RouterLink,
      MatCard,
      MatCardContent,
      MatButton,
      MatIcon,
      MatTableModule
  ],
  templateUrl: './policiesList.html',
  changeDetection: ChangeDetectionStrategy.OnPush,
  styleUrls: ['./policiesList.scss']
})
export class PoliciesList {


  //Inyectamos el servicio de policies
  private policyService = inject(PolicyService);
  //Inyectamos objeto Router para utilizar en update
  private router = inject(Router);
  //Inyectamos servicio de autenticación
  authService = inject(AuthService);

  //Datos de prueba
  /* policies = signal<Policy[]>([

    {
        policyNumber: 20,
        policyType: "Hogar",
        premium: 200.6,
        userId: 72
    },
    {
        policyNumber: 21,
        policyType: "Responsabilidad Civil",
        premium: 100.0,
        userId: 72
    },
    {
        policyNumber: 22,
        policyType: "Decesos",
        premium: 20.4,
        userId: 73
    },
    {
        policyNumber: 23,
        policyType: "Salud",
        premium: 120.0,
        userId: 73
    }
  ]); */

  /*   policies = signal<Policy[]>([]); */

  private policies = signal<Policy[]>([]);

  constructor() {
    this.loadPolicies();
  }

  getPolicies = computed(() => this.policies());


  // CARGAR PÓLIZAS

  private loadPolicies() {
    this.policyService.getPolicies().subscribe({
      next: (data) => (this.policies.set(data)),
      error: (e) => console.error("Error al obtener las pólizas de la base de datos: ", e)
    });
  }

  // EDITAR PÓLIZA
  editPolicy(policy: Policy){
    //Nos desplazamos a la ruta /dashboard/policies/form/:policyNumber
    this.router.navigate(["/dashboard/policies/form", policy.policyNumber]);
  }


  // ELIMINAR PÓLIZA

  deletePolicy(policy: Policy) {
    if(!policy) return;

    console.log("Póliza a eliminar: ", policy);

    if(!confirm(`¿Quieres eliminar la póliza? "${policy.policyNumber}"`)) return;

    this.policyService.deletePolicy(policy.policyNumber ?? 0).subscribe({

      next: () => {
        console.log("Póliza eliminada correctamente: ", policy);
        this.policies.update( (polizas) => {
          return polizas.filter( (p) => p.policyNumber !== policy.policyNumber)
        });
      },

      error: (e) => {
        console.error("Error al eliminar la póliza", e);
        alert("No se pudo eliminar la póliza");
      }

    });

  }



 }
