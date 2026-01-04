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

export const routes: Routes = [
    {path: '', component : HomeComponent},
    {path: 'box/all', component : BoxesComponent},
    {path: 'box/add', component : AddBoxComponent},
    {path: 'map', component : MapComponent},
    {path: 'reservation', component : ReservationComponent},
    {path: 'reservation/add', component : AddReservationComponent},
    {path: 'reservation/edit/:userId/:boxId', component : EditReservationComponent},
    {path: 'users', component : UsersComponent},
    {path: 'about', component : AboutComponent},
    {path: 'box/:id', component : BoxDetailComponent},
    { path: '**', redirectTo: '' }
];
