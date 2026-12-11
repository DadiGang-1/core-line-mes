import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ProductionSiteCard } from './production-site-card';

describe('ProductionSiteCard', () => {
  let component: ProductionSiteCard;
  let fixture: ComponentFixture<ProductionSiteCard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ProductionSiteCard]
    })
      .compileComponents();

    fixture = TestBed.createComponent(ProductionSiteCard);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
