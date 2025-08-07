export interface JobRequest {
  requestId: string;
  projectId: string;
  projectName: string;
  title: string;
  primarySkillRequired: string;
  secondarySkillRequired?: string;
  tertiarySkillRequired?: string;
  experience: number;
  numberOfOpenings: number;
  createdBy: string;
  createdDate: string;
  status: string;
  roleRequested: string;
  assignedToPm: string;
}