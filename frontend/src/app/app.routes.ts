import { Routes } from '@angular/router';
import { HomeComponent } from './components/home/home.component';
import { BoxesComponent } from './components/box/all/boxes.component';
import { UsersComponent } from './components/users/users.component';
import { BoxDetailComponent as BoxDetailComponent } from './components/box/{id}/box.component';
import { AddBoxComponent } from './components/box/add/add-box.component';
import { MapComponent } from './components/map/map.component';
import { AboutComponent } from './components/about/about.component';
import { ReservationComponent } from './components/reservation/all/reservation.component';
import { AddReservationComponent } from './components/reservation/add/add-reservation.component';
import { EditReservationComponent } from './components/reservation/edit/edit-reservation.component';
import { LoginComponent } from './components/login/login.component';
import { ProfileComponent } from './components/profile/profile.component';
import { RegisterComponent } from './components/register/register.component';
import { AuthGuard } from './guard/auth.guard';

export const routes: Routes = [
    {path: '', component : HomeComponent},
    {path: 'about', component : AboutComponent},
    {path: 'box/all', component : BoxesComponent, canActivate: [AuthGuard]},
    {path: 'box/add', component : AddBoxComponent, canActivate: [AuthGuard]},
    {path: 'box/:id', component : BoxDetailComponent, canActivate: [AuthGuard]},
    {path: 'map', component : MapComponent, canActivate: [AuthGuard]},
    {path: 'reservation', component : ReservationComponent},
    {path: 'reservation/add', component : AddReservationComponent},
    {path: 'reservation/edit/:userId/:boxId', component : EditReservationComponent},
    {path: 'login', component : LoginComponent},
    { path: 'profile', component: ProfileComponent },
    {path: 'register', component : RegisterComponent},
    { path: '**', redirectTo: '' }
];
