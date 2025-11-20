import { ChangeDetectionStrategy, Component, inject } from '@angular/core';
import FormPoliciesComponent from "../../component/form.component/form.component";
import { PolicyService } from '../../services/policyService.service';
import { ActivatedRoute, Router } from '@angular/router';
import { Policy } from '../../interfaces/policy.interface';

@Component({
  selector: 'app-policies-form',
  imports:  [FormPoliciesComponent],
  templateUrl: './policiesForm.html',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class PoliciesForm {

  //Inyectamos servicio
  private policyService = inject(PolicyService);
  //Inyectamos objeto router para redirigir
  private router = inject(Router);
  //Inyectamos objeto AcvtivatedRoute para recuperar el id
  private route = inject(ActivatedRoute);

  policy?: Policy;
  isEdit = false;
  policyNumber?:number;

  constructor() {
    const policyNumber = this.route.snapshot.paramMap.get("policyNumber");
    if(policyNumber) {
      this.isEdit = true;
      this.policyNumber = parseInt(policyNumber);
      //Guardamos la póliza recuperada
      this.policyService.getPolicyById(this.policyNumber).subscribe({
        next: (policy) => this.policy = policy,
        error: (e) => console.error("Error al cargar la póliza: ", e)
      });
    }
  }



  // INSERTAR NUEVA PÓLIZA O ACTUALIZARLA

    submitPolicy(policy: Policy){

      if(this.isEdit && this.policyNumber){
        //UPDATE
        this.policyService.updatePolicy(this.policyNumber, policy).subscribe({
          next: (policyDB) => {
            console.log("Póliza actualizada: ", policyDB);
            //Volvemos a la lista
            this.router.navigate(['/dashboard/policies/list']);
          },
          error: (e) => {
            console.error("Error al actualizar la póliza: ", e);
            alert("No se pudo actualizar la póliza");
          }
        })
      }else{
        //INSERT
        this.policyService.createPolicy(policy).subscribe({
          next: (policyDB) => {
            console.log("Póliza creada: ", policyDB);
            this.router.navigate(['/dashboard/policies/list']);
          },
          error: (e) => {
            console.error("Error al insertar nueva póliza: ", e);
            alert("El cliente con ese ID no existe");
          }
        });
      }


    }

 }
